#!/bin/bash

# Culture Closet App - Release Build Script
# This script prepares and builds the app for Play Store release

set -e  # Exit on any error

echo "🚀 Culture Closet App - Release Build Script"
echo "============================================="

# Check if required environment variables are set
check_env_vars() {
    echo "📋 Checking environment variables..."
    
    if [ -z "$KEYSTORE_PATH" ]; then
        echo "❌ KEYSTORE_PATH not set"
        exit 1
    fi
    
    if [ -z "$KEYSTORE_PASSWORD" ]; then
        echo "❌ KEYSTORE_PASSWORD not set" 
        exit 1
    fi
    
    if [ -z "$KEY_ALIAS" ]; then
        echo "❌ KEY_ALIAS not set"
        exit 1
    fi
    
    if [ -z "$KEY_PASSWORD" ]; then
        echo "❌ KEY_PASSWORD not set"
        exit 1
    fi
    
    echo "✅ All environment variables are set"
}

# Clean build directory
clean_build() {
    echo "🧹 Cleaning build directory..."
    ./gradlew clean
    echo "✅ Build directory cleaned"
}

# Run tests
run_tests() {
    echo "🧪 Running tests..."
    ./gradlew test
    echo "✅ Tests completed"
}

# Build release APK
build_apk() {
    echo "📱 Building release APK..."
    ./gradlew assembleProductionRelease
    echo "✅ APK built successfully"
}

# Build release AAB (preferred for Play Store)
build_aab() {
    echo "📦 Building release AAB..."
    ./gradlew bundleProductionRelease
    echo "✅ AAB built successfully"
}

# Verify outputs
verify_outputs() {
    echo "🔍 Verifying build outputs..."
    
    APK_PATH="app/build/outputs/apk/production/release/app-production-release.apk"
    AAB_PATH="app/build/outputs/bundle/productionRelease/app-production-release.aab"
    
    if [ -f "$APK_PATH" ]; then
        echo "✅ APK found: $APK_PATH"
        ls -lh "$APK_PATH"
    else
        echo "❌ APK not found"
    fi
    
    if [ -f "$AAB_PATH" ]; then
        echo "✅ AAB found: $AAB_PATH"
        ls -lh "$AAB_PATH"
    else
        echo "❌ AAB not found"
    fi
}

# Generate release notes
generate_release_notes() {
    echo "📝 Generating release notes..."
    
    cat > release-notes.txt << EOF
Culture Closet App - Version $(grep "versionName" app/build.gradle | cut -d'"' -f2)

🎉 What's New:
• Modern adaptive icons for Android 8.0+
• Improved splash screen with cultural design elements
• Enhanced performance and stability
• Better integration with Culture Closet website
• Crash reporting and analytics for better user experience

🔧 Technical Improvements:
• Updated to latest Android build tools
• Optimized app size with R8 code shrinking
• Added staging environment for testing
• Improved security with proper keystore handling
• Firebase integration for monitoring

📱 Supported Android Versions:
• Minimum: Android 5.0 (API 21)
• Target: Android 14 (API 35)
• Optimized for: Android 8.0+ with adaptive features

For support, visit: https://www.culturecloset.ca/support
EOF

    echo "✅ Release notes generated: release-notes.txt"
}

# Main execution
main() {
    echo "Starting release build process..."
    
    check_env_vars
    clean_build
    # run_tests  # Uncomment when you have tests
    build_aab
    build_apk
    verify_outputs
    generate_release_notes
    
    echo ""
    echo "🎉 Release build completed successfully!"
    echo "📦 Upload the AAB file to Play Console for distribution"
    echo "📱 Use the APK for direct installation/testing"
}

# Execute main function
main "$@"