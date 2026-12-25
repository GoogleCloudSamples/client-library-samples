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

// [START alloydb_v1alpha_alloydbadmin_connectioninfo_get]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1alpha"
	alloydbpb "cloud.google.com/go/alloydb/apiv1alpha/alloydbpb"
)

// getConnectionInfo retrieves connection metadata for an AlloyDB instance.
func getConnectionInfo(ctx context.Context, w io.Writer, projectID string, locationID string, clusterID string, instanceID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/clusters/%s/instances/%s", projectID, locationID, clusterID, instanceID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient failed: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.GetConnectionInfoRequest{
		Parent: parent,
	}

	connInfo, err := client.GetConnectionInfo(ctx, req)
	if err != nil {
		return fmt.Errorf("GetConnectionInfo failed: %w", err)
	}

	fmt.Fprintf(w, "Connection IP address: %s\n", connInfo.GetIpAddress())
	return nil
}

// [END alloydb_v1alpha_alloydbadmin_connectioninfo_get]