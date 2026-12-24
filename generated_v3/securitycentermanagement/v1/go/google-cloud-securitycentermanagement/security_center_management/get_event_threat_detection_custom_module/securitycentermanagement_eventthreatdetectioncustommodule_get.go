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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
)

// getEventThreatDetectionCustomModule retrieves a specific Event Threat Detection custom module.
func getEventThreatDetectionCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string, eventThreatDetectionCustomModuleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/eventThreatDetectionCustomModules/%s", projectID, locationID, eventThreatDetectionCustomModuleID)

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.GetEventThreatDetectionCustomModuleRequest{
		Name: name,
	}

	module, err := client.GetEventThreatDetectionCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("getting event threat detection custom module %q in project %q and location %q: %w", eventThreatDetectionCustomModuleID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved Event Threat Detection custom module: %s\n", module.GetName())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]