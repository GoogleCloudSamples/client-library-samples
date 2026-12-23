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

// [START securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
)

// getEffectiveSecurityHealthAnalyticsCustomModule retrieves an effective Security Health Analytics custom module.
func getEffectiveSecurityHealthAnalyticsCustomModule(ctx context.Context, w io.Writer, locationID string, projectID string, effectiveSecurityHealthAnalyticsCustomModuleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/effectiveSecurityHealthAnalyticsCustomModules/%s", projectID, locationID, effectiveSecurityHealthAnalyticsCustomModuleID)

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.GetEffectiveSecurityHealthAnalyticsCustomModuleRequest{
		Name: name,
	}

	resp, err := client.GetEffectiveSecurityHealthAnalyticsCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("getting effective security health analytics custom module %q in location %q in project %q: %w", effectiveSecurityHealthAnalyticsCustomModuleID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved effective Security Health Analytics custom module: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Enablement state: %s\n", resp.GetEnablementState())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]