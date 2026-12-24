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

// [START bigquerydatatransfer_v1_datatransferservice_transferconfig_update]

import (
	"context"
	"fmt"
	"io"

	bigquerydatatransfer "cloud.google.com/go/bigquery/datatransfer/apiv1"
	datatransferpb "cloud.google.com/go/bigquery/datatransfer/apiv1/datatransferpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateTransferConfig updates the display name of a transfer configuration.
func updateTransferConfig(ctx context.Context, w io.Writer, projectID string, locationID string, transferConfigID string) error {
	client, err := bigquerydatatransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("bigquerydatatransfer.NewClient: %w", err)
	}
	defer client.Close()

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}
	transferConfig := &datatransferpb.TransferConfig{
		Name:        fmt.Sprintf("projects/%s/locations/%s/transferConfigs/%s", projectID, locationID, transferConfigID),
		DisplayName: "Updated Transfer Configuration",
	}

	req := &datatransferpb.UpdateTransferConfigRequest{
		TransferConfig: transferConfig,
		UpdateMask:     updateMask,
	}

	resp, err := client.UpdateTransferConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateTransferConfig: %w", err)
	}

	fmt.Fprintf(w, "Updated transfer configuration: %s\n", resp.GetName())
	return nil
}

// [END bigquerydatatransfer_v1_datatransferservice_transferconfig_update]