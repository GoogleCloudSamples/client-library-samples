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

// [START datafusion_v1_datafusion_restart_instance]

import (
	"context"
	"fmt"
	"io"

	datafusion "cloud.google.com/go/datafusion/apiv1"
	datafusionpb "cloud.google.com/go/datafusion/apiv1/datafusionpb"
)

// restartInstance restarts an existing Cloud Data Fusion instance.
func restartInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)

	client, err := datafusion.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("datafusion.NewClient: %w", err)
	}
	defer client.Close()

	req := &datafusionpb.RestartInstanceRequest{
		Name: name,
	}

	op, err := client.RestartInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("RestartInstance: %w", err)
	}

	// Wait for the long-running operation to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Restarted instance: %s\n", resp.GetName())

	return nil
}

// [END datafusion_v1_datafusion_restart_instance]