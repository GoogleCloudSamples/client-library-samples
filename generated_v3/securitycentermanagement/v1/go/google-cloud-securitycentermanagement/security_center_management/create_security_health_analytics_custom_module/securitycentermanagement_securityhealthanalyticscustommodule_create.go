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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	securitycentermanagementpb "cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
	expr "google.golang.org/genproto/googleapis/type/expr"
)

// createSecurityHealthAnalyticsCustomModule creates a new Security Health Analytics custom module.
func createSecurityHealthAnalyticsCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	securityHealthAnalyticsCustomModule := &securitycentermanagementpb.SecurityHealthAnalyticsCustomModule{
		DisplayName:     "example_custom_module",
		EnablementState: securitycentermanagementpb.SecurityHealthAnalyticsCustomModule_ENABLED,
		CustomConfig: &securitycentermanagementpb.CustomConfig{
			Predicate: &expr.Expr{
				Expression: "has(resource.labels)",
			},
			ResourceSelector: &securitycentermanagementpb.CustomConfig_ResourceSelector{
				ResourceTypes: []string{"cloudresourcemanager.googleapis.com/Project"},
			},
			Severity:       securitycentermanagementpb.CustomConfig_MEDIUM,
			Description:    "Validates that labels are present on the project resource.",
			Recommendation: "Configure resource labels in the project settings.",
		},
	}

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating security center management client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.CreateSecurityHealthAnalyticsCustomModuleRequest{
		Parent:                              parent,
		SecurityHealthAnalyticsCustomModule: securityHealthAnalyticsCustomModule,
	}

	resp, err := client.CreateSecurityHealthAnalyticsCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("creating Security Health Analytics custom module in project %q and location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created Security Health Analytics custom module: %s\n", resp.GetName())
	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]