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

// [START dialogflow_v3_securitysettingsservice_securitysettings_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateSecuritySettings updates the display name of existing Dialogflow CX security settings.
func updateSecuritySettings(ctx context.Context, w io.Writer, projectID string, locationID string, securitySettingsID string) error {
	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSecuritySettingsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating SecuritySettingsClient: %w", err)
	}
	defer client.Close()

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	securitySettings := &cxpb.SecuritySettings{
		Name:        fmt.Sprintf("projects/%s/locations/%s/securitySettings/%s", projectID, locationID, securitySettingsID),
		DisplayName: "Updated Security Settings",
	}

	req := &cxpb.UpdateSecuritySettingsRequest{
		SecuritySettings: securitySettings,
		UpdateMask:       updateMask,
	}

	resp, err := client.UpdateSecuritySettings(ctx, req)
	if err != nil {
		return fmt.Errorf("updating security settings %q in location %q of project %q: %w", securitySettingsID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated security settings: %s\n", resp.GetName())

	return nil
}

// [END dialogflow_v3_securitysettingsservice_securitysettings_update]