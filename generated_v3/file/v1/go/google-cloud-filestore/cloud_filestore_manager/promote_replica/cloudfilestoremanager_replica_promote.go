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

// [START file_v1_cloudfilestoremanager_promote_replica]

import (
	"context"
	"fmt"
	"io"

	file "cloud.google.com/go/filestore/apiv1"
	filestorepb "cloud.google.com/go/filestore/apiv1/filestorepb"
)

// promoteReplica promotes a standby Filestore instance to active.
func promoteReplica(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)

	client, err := file.NewCloudFilestoreManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("NewCloudFilestoreManagerClient failed: %w", err)
	}
	defer client.Close()

	req := &filestorepb.PromoteReplicaRequest{
		Name: name,
	}

	op, err := client.PromoteReplica(ctx, req)
	if err != nil {
		return fmt.Errorf("PromoteReplica failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	instance, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("PromoteReplica operation failed: %w", err)
	}

	fmt.Fprintf(w, "Promoted replica instance: %s\n", instance.GetName())
	return nil
}

// [END file_v1_cloudfilestoremanager_promote_replica]