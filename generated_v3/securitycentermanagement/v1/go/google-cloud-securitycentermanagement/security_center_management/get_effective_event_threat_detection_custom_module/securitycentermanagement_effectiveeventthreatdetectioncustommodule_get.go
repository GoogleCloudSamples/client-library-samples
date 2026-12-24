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

// [START securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]
import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	securitycentermanagementpb "cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
)

// getEffectiveEventThreatDetectionCustomModule retrieves an effective Event Threat Detection custom module.
func getEffectiveEventThreatDetectionCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string, effectiveEventThreatDetectionCustomModuleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/effectiveEventThreatDetectionCustomModules/%s", projectID, locationID, effectiveEventThreatDetectionCustomModuleID)

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.GetEffectiveEventThreatDetectionCustomModuleRequest{
		Name: name,
	}

	module, err := client.GetEffectiveEventThreatDetectionCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("getting effective Event Threat Detection custom module %q in location %q and project %q: %w", effectiveEventThreatDetectionCustomModuleID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved effective Event Threat Detection custom module: %s\n", module.GetName())
	fmt.Fprintf(w, "Display name: %s\n", module.GetDisplayName())
	fmt.Fprintf(w, "Enablement state: %s\n", module.GetEnablementState())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]