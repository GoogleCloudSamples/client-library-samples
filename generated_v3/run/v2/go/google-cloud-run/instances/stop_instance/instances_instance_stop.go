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

// [START run_v2_instances_stop_instance]

import (
	"context"
	"fmt"
	"io"

	run "cloud.google.com/go/run/apiv2"
	"cloud.google.com/go/run/apiv2/runpb"
)

// stopInstance stops a running Cloud Run instance.
func stopInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)

	client, err := run.NewInstancesClient(ctx)
	if err != nil {
		return fmt.Errorf("creating InstancesClient: %w", err)
	}
	defer client.Close()

	req := &runpb.StopInstanceRequest{
		Name: name,
	}

	op, err := client.StopInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("stopping instance %q in project %q and location %q: %w", instanceID, projectID, locationID, err)
	}

	instance, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for instance %q to stop in project %q and location %q: %w", instanceID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Stopped instance: %s\n", instance.GetName())
	return nil
}

// [END run_v2_instances_stop_instance]