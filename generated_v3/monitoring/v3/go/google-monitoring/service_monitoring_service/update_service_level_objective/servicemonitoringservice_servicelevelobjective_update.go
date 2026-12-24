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

// [START monitoring_v2_servicemonitoringservice_servicelevelobjective_update]

import (
	"context"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateServiceLevelObjective updates an existing ServiceLevelObjective in Cloud Monitoring.
func updateServiceLevelObjective(ctx context.Context, w io.Writer, projectID string, serviceID string, serviceLevelObjectiveID string) error {
	client, err := monitoring.NewServiceMonitoringClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ServiceMonitoringClient: %w", err)
	}
	defer client.Close()

	sloName := fmt.Sprintf("projects/%s/services/%s/serviceLevelObjectives/%s", projectID, serviceID, serviceLevelObjectiveID)
	serviceLevelObjective := &monitoringpb.ServiceLevelObjective{
		Name:        sloName,
		DisplayName: "Updated Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	req := &monitoringpb.UpdateServiceLevelObjectiveRequest{
		ServiceLevelObjective: serviceLevelObjective,
		UpdateMask:            updateMask,
	}

	resp, err := client.UpdateServiceLevelObjective(ctx, req)
	if err != nil {
		return fmt.Errorf("updating service level objective %q for service %q in project %q: %w", serviceLevelObjectiveID, serviceID, projectID, err)
	}

	fmt.Fprintf(w, "Updated service level objective: %s\n", resp.GetName())
	return nil
}

// [END monitoring_v2_servicemonitoringservice_servicelevelobjective_update]