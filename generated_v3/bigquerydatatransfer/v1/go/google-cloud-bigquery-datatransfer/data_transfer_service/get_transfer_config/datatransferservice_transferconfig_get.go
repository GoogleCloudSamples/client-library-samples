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

// [START bigquerydatatransfer_v1_datatransferservice_transferconfig_get]

import (
	"context"
	"fmt"
	"io"

	bigquerydatatransfer "cloud.google.com/go/bigquery/datatransfer/apiv1"
	"cloud.google.com/go/bigquery/datatransfer/apiv1/datatransferpb"
)

// getTransferConfig retrieves metadata for an existing BigQuery Data Transfer Service configuration.
func getTransferConfig(ctx context.Context, w io.Writer, projectID string, transferConfigID string, locationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/transferConfigs/%s", projectID, locationID, transferConfigID)

	client, err := bigquerydatatransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("bigquerydatatransfer.NewClient: %w", err)
	}
	defer client.Close()

	req := &datatransferpb.GetTransferConfigRequest{
		Name: name,
	}

	config, err := client.GetTransferConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("client.GetTransferConfig: %w", err)
	}

	fmt.Fprintf(w, "Retrieved transfer config: %s\n", config.GetName())
	fmt.Fprintf(w, "Display name: %s\n", config.GetDisplayName())
	fmt.Fprintf(w, "Data source ID: %s\n", config.GetDataSourceId())

	return nil
}

// [END bigquerydatatransfer_v1_datatransferservice_transferconfig_get]