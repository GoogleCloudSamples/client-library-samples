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

// [START migrationcenter_v1_migrationcenter_preferenceset_update]

import (
	"context"
	"fmt"
	"io"

	migrationcenter "cloud.google.com/go/migrationcenter/apiv1"
	migrationcenterpb "cloud.google.com/go/migrationcenter/apiv1/migrationcenterpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePreferenceSet updates the description of an existing preference set.
func updatePreferenceSet(ctx context.Context, w io.Writer, projectID string, locationID string, preferenceSetID string) error {
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}
	preferenceSet := &migrationcenterpb.PreferenceSet{
		Name:        fmt.Sprintf("projects/%s/locations/%s/preferenceSets/%s", projectID, locationID, preferenceSetID),
		Description: "Updated description",
	}

	client, err := migrationcenter.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("migrationcenter.NewClient: %w", err)
	}
	defer client.Close()

	req := &migrationcenterpb.UpdatePreferenceSetRequest{
		UpdateMask:    updateMask,
		PreferenceSet: preferenceSet,
	}

	op, err := client.UpdatePreferenceSet(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdatePreferenceSet: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated preference set: %s\n", resp.GetName())
	return nil
}

// [END migrationcenter_v1_migrationcenter_preferenceset_update]