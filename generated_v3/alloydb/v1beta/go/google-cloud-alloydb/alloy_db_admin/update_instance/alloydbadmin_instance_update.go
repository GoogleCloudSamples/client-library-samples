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

// [START alloydb_v1beta_alloydbadmin_instance_update]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	"cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateInstance updates the display name of an existing AlloyDB instance.
func updateInstance(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, instanceID string) error {
	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("alloydb.NewAlloyDBAdminClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/instances/%s", projectID, locationID, clusterID, instanceID)
	instance := &alloydbpb.Instance{
		Name:        name,
		DisplayName: "Updated Instance",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	req := &alloydbpb.UpdateInstanceRequest{
		UpdateMask: updateMask,
		Instance:   instance,
	}

	op, err := client.UpdateInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateInstance: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated instance: %s\n", resp.GetName())
	return nil
}

// [END alloydb_v1beta_alloydbadmin_instance_update]