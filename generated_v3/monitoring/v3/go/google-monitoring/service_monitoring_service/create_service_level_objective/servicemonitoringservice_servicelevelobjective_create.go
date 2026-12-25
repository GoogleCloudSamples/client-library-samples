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

// [START monitoring_v2_servicemonitoringservice_servicelevelobjective_create]

import (
	"context"
	"fmt"
	"io"
	"time"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/protobuf/types/known/durationpb"
)

// Use the CreateServiceLevelObjective method.
func createServiceLevelObjective(ctx context.Context, w io.Writer, serviceID string, serviceLevelObjectiveID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/services/%s", projectID, serviceID)

	ratio := &monitoringpb.TimeSeriesRatio{
		GoodServiceFilter:  `metric.type="serviceruntime.googleapis.com/api/request_count" resource.type="consumed_api" metric.label.response_code_class="2xx"`,
		TotalServiceFilter: `metric.type="serviceruntime.googleapis.com/api/request_count" resource.type="consumed_api"`,
	}
	requestBased := &monitoringpb.RequestBasedSli{
		Method: &monitoringpb.RequestBasedSli_GoodTotalRatio{
			GoodTotalRatio: ratio,
		},
	}
	sli := &monitoringpb.ServiceLevelIndicator{
		Type: &monitoringpb.ServiceLevelIndicator_RequestBased{
			RequestBased: requestBased,
		},
	}
	serviceLevelObjective := &monitoringpb.ServiceLevelObjective{
		DisplayName: "99% Successful Requests over 24 Hours",
		Goal:        0.99,
		Period: &monitoringpb.ServiceLevelObjective_RollingPeriod{
			RollingPeriod: durationpb.New(24 * time.Hour),
		},
		ServiceLevelIndicator: sli,
	}

	client, err := monitoring.NewServiceMonitoringClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ServiceMonitoringClient: %w", err)
	}
	defer client.Close()

	req := &monitoringpb.CreateServiceLevelObjectiveRequest{
		Parent:                  parent,
		ServiceLevelObjectiveId: serviceLevelObjectiveID,
		ServiceLevelObjective:   serviceLevelObjective,
	}

	resp, err := client.CreateServiceLevelObjective(ctx, req)
	if err != nil {
		return fmt.Errorf("creating service level objective %q for service %q in project %q: %w", serviceLevelObjectiveID, serviceID, projectID, err)
	}

	fmt.Fprintf(w, "Created service level objective: %s\n", resp.GetName())
	return nil
}

// [END monitoring_v2_servicemonitoringservice_servicelevelobjective_create]