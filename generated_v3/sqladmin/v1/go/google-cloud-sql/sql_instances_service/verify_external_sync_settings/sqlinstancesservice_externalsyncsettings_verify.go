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

// [START sqladmin_v1_sqlinstancesservice_verify_external_sync_settings]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// verifyExternalSyncSettings verifies the external sync settings of a Cloud SQL instance.
func verifyExternalSyncSettings(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	syncMode := sqlpb.SqlInstancesVerifyExternalSyncSettingsRequest_ONLINE

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient(project=%q, instance=%q): %w", projectID, instanceID, err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesVerifyExternalSyncSettingsRequest{
		Project:  projectID,
		Instance: instanceID,
		SyncMode: syncMode,
	}

	resp, err := client.VerifyExternalSyncSettings(ctx, req)
	if err != nil {
		return fmt.Errorf("VerifyExternalSyncSettings(project=%q, instance=%q): %w", projectID, instanceID, err)
	}

	fmt.Fprintf(w, "Verification completed. Kind: %s, Violations: %d, Warnings: %d\n", resp.GetKind(), len(resp.GetErrors()), len(resp.GetWarnings()))
	for _, errDetail := range resp.GetErrors() {
		fmt.Fprintf(w, "Violation type: %v\n", errDetail.GetType())
	}
	for _, warnDetail := range resp.GetWarnings() {
		fmt.Fprintf(w, "Warning type: %v\n", warnDetail.GetType())
	}

	return nil
}

// [END sqladmin_v1_sqlinstancesservice_verify_external_sync_settings]
