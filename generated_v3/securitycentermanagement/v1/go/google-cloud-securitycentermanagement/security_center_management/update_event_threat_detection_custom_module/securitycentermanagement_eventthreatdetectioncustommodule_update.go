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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateEventThreatDetectionCustomModule updates an existing Event Threat Detection custom module.
func updateEventThreatDetectionCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string, eventThreatDetectionCustomModuleID string) error {
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}
	eventThreatDetectionCustomModule := &securitycentermanagementpb.EventThreatDetectionCustomModule{
		Name:        fmt.Sprintf("projects/%s/locations/%s/eventThreatDetectionCustomModules/%s", projectID, locationID, eventThreatDetectionCustomModuleID),
		DisplayName: "Updated Custom Module Display Name",
	}

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating security center management client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.UpdateEventThreatDetectionCustomModuleRequest{
		UpdateMask:                       updateMask,
		EventThreatDetectionCustomModule: eventThreatDetectionCustomModule,
	}

	resp, err := client.UpdateEventThreatDetectionCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("updating event threat detection custom module %q in project %q, location %q: %w", eventThreatDetectionCustomModuleID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated Event Threat Detection custom module: %s\n", resp.GetName())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_update]