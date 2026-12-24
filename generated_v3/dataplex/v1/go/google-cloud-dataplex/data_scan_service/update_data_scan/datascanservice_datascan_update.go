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

// [START dataplex_v1_datascanservice_datascan_update]

import (
	"context"
	"fmt"
	"io"

	dataplex "cloud.google.com/go/dataplex/apiv1"
	"cloud.google.com/go/dataplex/apiv1/dataplexpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDataScan updates the description of an existing data scan.
func updateDataScan(ctx context.Context, w io.Writer, projectID string, locationID string, dataScanID string) error {
	dataScan := &dataplexpb.DataScan{
		Name:        fmt.Sprintf("projects/%s/locations/%s/dataScans/%s", projectID, locationID, dataScanID),
		Description: "Updated description for the data scan",
		Spec: &dataplexpb.DataScan_DataProfileSpec{
			DataProfileSpec: &dataplexpb.DataProfileSpec{},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := dataplex.NewDataScanClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataScanClient: %w", err)
	}
	defer client.Close()

	req := &dataplexpb.UpdateDataScanRequest{
		DataScan:   dataScan,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateDataScan(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDataScan: %w", err)
	}

	scan, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Updated data scan: %s\n", scan.GetName())
	return nil
}

// [END dataplex_v1_datascanservice_datascan_update]