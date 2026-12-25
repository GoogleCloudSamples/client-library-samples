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

// [START migrationcenter_v1_migrationcenter_errorframe_get]

import (
	"context"
	"fmt"
	"io"
	"time"

	migrationcenter "cloud.google.com/go/migrationcenter/apiv1"
	migrationcenterpb "cloud.google.com/go/migrationcenter/apiv1/migrationcenterpb"
)

// Use the GetErrorFrame method.
func getErrorFrame(ctx context.Context, w io.Writer, projectID string, locationID string, sourceID string, errorFrameID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/sources/%s/errorFrames/%s", projectID, locationID, sourceID, errorFrameID)

	client, err := migrationcenter.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &migrationcenterpb.GetErrorFrameRequest{
		Name: name,
		View: migrationcenterpb.ErrorFrameView_ERROR_FRAME_VIEW_FULL,
	}

	frame, err := client.GetErrorFrame(ctx, req)
	if err != nil {
		return fmt.Errorf("GetErrorFrame failed: %w", err)
	}

	fmt.Fprintf(w, "Resource ID: %s\n", frame.GetName())
	if ts := frame.GetIngestionTime(); ts != nil {
		fmt.Fprintf(w, "Ingestion Time: %s\n", ts.AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Violations Count: %d\n", len(frame.GetViolations()))
	return nil
}

// [END migrationcenter_v1_migrationcenter_errorframe_get]