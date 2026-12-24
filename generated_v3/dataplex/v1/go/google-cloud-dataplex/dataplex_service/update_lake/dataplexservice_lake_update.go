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

// [START dataplex_v1_dataplexservice_lake_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateLake updates the description of an existing Dataplex lake.
func updateLake(ctx context.Context, w io.Writer, projectID string, locationID string, lakeID string) error {
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}
	lake := &dataplexpb.Lake{
		Name:        fmt.Sprintf("projects/%s/locations/%s/lakes/%s", projectID, locationID, lakeID),
		Description: "Updated description for example lake",
	}

	client, err := dataplex.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateLakeRequest{
		UpdateMask: updateMask,
		Lake:       lake,
	}

	op, err := client.UpdateLake(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateLake failed: %w", err)
	}

	updatedLake, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated lake: %s\n", updatedLake.GetName())
	return nil
}

// [END dataplex_v1_dataplexservice_lake_update]