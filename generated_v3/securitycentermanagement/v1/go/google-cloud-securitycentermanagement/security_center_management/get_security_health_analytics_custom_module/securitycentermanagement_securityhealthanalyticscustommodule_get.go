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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_get]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
)

// getSecurityHealthAnalyticsCustomModule retrieves an existing Security Health Analytics custom module.
func getSecurityHealthAnalyticsCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string, securityHealthAnalyticsCustomModuleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/securityHealthAnalyticsCustomModules/%s", projectID, locationID, securityHealthAnalyticsCustomModuleID)

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.GetSecurityHealthAnalyticsCustomModuleRequest{
		Name: name,
	}

	resp, err := client.GetSecurityHealthAnalyticsCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("getting custom module %q in project %q and location %q: %w", securityHealthAnalyticsCustomModuleID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved custom module: %s\n", resp.GetName())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_get]