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

// [START sqladmin_v1beta4_sqlconnectservice_connectsettings_get]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqlpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// getConnectSettings retrieves connection settings for a Cloud SQL instance.
func getConnectSettings(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlConnectRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlConnectRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.GetConnectSettingsRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	resp, err := client.GetConnectSettings(ctx, req)
	if err != nil {
		return fmt.Errorf("client.GetConnectSettings failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved connect settings for instance: %s\n", instanceID)
	fmt.Fprintf(w, "Database version: %s\n", resp.GetDatabaseVersion())
	fmt.Fprintf(w, "Backend type: %s\n", resp.GetBackendType().String())

	return nil
}

// [END sqladmin_v1beta4_sqlconnectservice_connectsettings_get]