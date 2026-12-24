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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]

import (
	"context"
	"fmt"
	"io"

	securitycentermanagement "cloud.google.com/go/securitycentermanagement/apiv1"
	"cloud.google.com/go/securitycentermanagement/apiv1/securitycentermanagementpb"
	"google.golang.org/protobuf/types/known/structpb"
)

// createEventThreatDetectionCustomModule creates an Event Threat Detection custom module.
func createEventThreatDetectionCustomModule(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	config, err := structpb.NewStruct(map[string]any{
		"ips": []any{"192.0.2.1"},
		"metadata": map[string]any{
			"severity":    "HIGH",
			"description": "Detector for communication with configured bad IP addresses",
		},
	})
	if err != nil {
		return fmt.Errorf("creating detector configuration: %w", err)
	}

	eventThreatDetectionCustomModule := &securitycentermanagementpb.EventThreatDetectionCustomModule{
		Type:            "CONFIGURABLE_BAD_IP",
		DisplayName:     "example_etd_custom_module",
		EnablementState: securitycentermanagementpb.EventThreatDetectionCustomModule_ENABLED,
		Config:          config,
	}

	client, err := securitycentermanagement.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &securitycentermanagementpb.CreateEventThreatDetectionCustomModuleRequest{
		Parent:                           parent,
		EventThreatDetectionCustomModule: eventThreatDetectionCustomModule,
	}

	module, err := client.CreateEventThreatDetectionCustomModule(ctx, req)
	if err != nil {
		return fmt.Errorf("creating event threat detection custom module in project %q, location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created Event Threat Detection custom module: %s\n", module.GetName())

	return nil
}

// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_create]