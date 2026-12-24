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

// [START composer_v1_environments_save_snapshot]

import (
	"context"
	"fmt"
	"io"

	composer "cloud.google.com/go/orchestration/airflow/service/apiv1"
	servicepb "cloud.google.com/go/orchestration/airflow/service/apiv1/servicepb"
)

// saveSnapshot saves a snapshot of a Cloud Composer environment.
func saveSnapshot(ctx context.Context, w io.Writer, projectID string, locationID string, environmentID string, snapshotLocation string) error {
	client, err := composer.NewEnvironmentsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEnvironmentsClient: %w", err)
	}
	defer client.Close()

	environmentResource := fmt.Sprintf("projects/%s/locations/%s/environments/%s", projectID, locationID, environmentID)

	req := &servicepb.SaveSnapshotRequest{
		Environment:      environmentResource,
		SnapshotLocation: snapshotLocation,
	}

	op, err := client.SaveSnapshot(ctx, req)
	if err != nil {
		return fmt.Errorf("SaveSnapshot: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Snapshot saved to: %s\n", resp.GetSnapshotPath())
	return nil
}

// [END composer_v1_environments_save_snapshot]