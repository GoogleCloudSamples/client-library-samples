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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_add_ip_override]

import (
	"context"
	"fmt"
	"io"

	recaptchaenterprise "cloud.google.com/go/recaptchaenterprise/v2/apiv1"
	recaptchaenterprisepb "cloud.google.com/go/recaptchaenterprise/v2/apiv1/recaptchaenterprisepb"
)

// addIpOverride adds an IP override to an existing reCAPTCHA Enterprise key.
func addIpOverride(ctx context.Context, w io.Writer, projectID string, keyID string) error {
	name := fmt.Sprintf("projects/%s/keys/%s", projectID, keyID)
	ipOverrideData := &recaptchaenterprisepb.IpOverrideData{
		Ip:           "198.51.100.1",
		OverrideType: recaptchaenterprisepb.IpOverrideData_ALLOW,
	}

	client, err := recaptchaenterprise.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating reCAPTCHA Enterprise client: %w", err)
	}
	defer client.Close()

	req := &recaptchaenterprisepb.AddIpOverrideRequest{
		Name:           name,
		IpOverrideData: ipOverrideData,
	}

	_, err = client.AddIpOverride(ctx, req)
	if err != nil {
		return fmt.Errorf("adding IP override to key %q in project %q: %w", keyID, projectID, err)
	}

	fmt.Fprintf(w, "Added IP override to key %s\n", name)

	return nil
}

// [END recaptchaenterprise_v1_recaptchaenterpriseservice_add_ip_override]