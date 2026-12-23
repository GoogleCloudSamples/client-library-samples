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

// [START datalineage_v1_lineage_process_get]

import (
	"context"
	"fmt"
	"io"

	datalineage "cloud.google.com/go/datacatalog/lineage/apiv1"
	lineagepb "cloud.google.com/go/datacatalog/lineage/apiv1/lineagepb"
)

// getProcess retrieves an existing Lineage process by its resource name.
func getProcess(ctx context.Context, w io.Writer, projectID string, locationID string, processID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processes/%s", projectID, locationID, processID)

	client, err := datalineage.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("datalineage.NewClient: %w", err)
	}
	defer client.Close()

	req := &lineagepb.GetProcessRequest{
		Name: name,
	}

	process, err := client.GetProcess(ctx, req)
	if err != nil {
		return fmt.Errorf("client.GetProcess: %w", err)
	}

	fmt.Fprintf(w, "Retrieved process: %s\n", process.GetName())

	return nil
}

// [END datalineage_v1_lineage_process_get]