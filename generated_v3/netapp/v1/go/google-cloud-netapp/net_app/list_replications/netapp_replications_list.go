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

// [START netapp_v1_netapp_replications_list]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
	"google.golang.org/api/iterator"
)

// listReplications retrieves and lists all NetApp replications for a given volume.
func listReplications(ctx context.Context, w io.Writer, projectID string, locationID string, volumeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/volumes/%s", projectID, locationID, volumeID)

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.ListReplicationsRequest{
		Parent: parent,
	}

	it := client.ListReplications(ctx, req)
	count := 0
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("Next failed: %w", err)
		}
		fmt.Fprintf(w, "Replication: %s (State: %s)\n", resp.GetName(), resp.GetState())
		count++
	}
	fmt.Fprintf(w, "Listed %d replication(s) for %s\n", count, parent)

	return nil
}

// [END netapp_v1_netapp_replications_list]