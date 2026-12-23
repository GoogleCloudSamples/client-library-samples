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

// [START servicemanagement_v1_servicemanager_servicerollout_create]

import (
	"context"
	"fmt"
	"io"

	servicemanagement "cloud.google.com/go/servicemanagement/apiv1"
	servicemanagementpb "cloud.google.com/go/servicemanagement/apiv1/servicemanagementpb"
)

// createServiceRollout creates a new service configuration rollout with 100% traffic.
func createServiceRollout(ctx context.Context, w io.Writer, serviceConfigID string, serviceName string) error {
	rollout := &servicemanagementpb.Rollout{
		ServiceName: serviceName,
		Strategy: &servicemanagementpb.Rollout_TrafficPercentStrategy_{
			TrafficPercentStrategy: &servicemanagementpb.Rollout_TrafficPercentStrategy{
				Percentages: map[string]float64{
					serviceConfigID: 100.0,
				},
			},
		},
	}

	client, err := servicemanagement.NewServiceManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating service manager client: %w", err)
	}
	defer client.Close()

	req := &servicemanagementpb.CreateServiceRolloutRequest{
		ServiceName: serviceName,
		Rollout:     rollout,
	}

	// CreateServiceRollout initiates a long-running operation.
	op, err := client.CreateServiceRollout(ctx, req)
	if err != nil {
		return fmt.Errorf("creating service rollout for service %q: %w", serviceName, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for rollout creation for service %q: %w", serviceName, err)
	}

	fmt.Fprintf(w, "Created rollout: %s\n", resp.GetRolloutId())
	return nil
}

// [END servicemanagement_v1_servicemanager_servicerollout_create]