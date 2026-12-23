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

// [START datafusion_v1_datafusion_instance_update]

import (
	"context"
	"fmt"
	"io"

	datafusion "cloud.google.com/go/datafusion/apiv1"
	datafusionpb "cloud.google.com/go/datafusion/apiv1/datafusionpb"
)

// updateInstance updates an existing Cloud Data Fusion instance.
func updateInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	instance := &datafusionpb.Instance{
		Name: fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID),
		Labels: map[string]string{
			"env": "test",
		},
	}

	client, err := datafusion.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &datafusionpb.UpdateInstanceRequest{
		Instance: instance,
	}

	op, err := client.UpdateInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateInstance failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated instance: %s\n", resp.GetName())
	return nil
}

// [END datafusion_v1_datafusion_instance_update]