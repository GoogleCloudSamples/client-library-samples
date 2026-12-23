// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_key_create]

import (
	"context"
	"fmt"
	"io"

	recaptchaenterprise "cloud.google.com/go/recaptchaenterprise/v2/apiv1"
	recaptchaenterprisepb "cloud.google.com/go/recaptchaenterprise/v2/apiv1/recaptchaenterprisepb"
)

// createKey creates a reCAPTCHA Enterprise key for a project.
func createKey(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	webSettings := &recaptchaenterprisepb.WebKeySettings{
		IntegrationType: recaptchaenterprisepb.WebKeySettings_SCORE,
		AllowAllDomains: true,
	}

	key := &recaptchaenterprisepb.Key{
		DisplayName: "example-key",
		PlatformSettings: &recaptchaenterprisepb.Key_WebSettings{
			WebSettings: webSettings,
		},
	}

	client, err := recaptchaenterprise.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &recaptchaenterprisepb.CreateKeyRequest{
		Parent: parent,
		Key:    key,
	}

	resp, err := client.CreateKey(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateKey failed: %w", err)
	}

	fmt.Fprintf(w, "Created key: %s\n", resp.GetName())
	return nil
}

// [END recaptchaenterprise_v1_recaptchaenterpriseservice_key_create]