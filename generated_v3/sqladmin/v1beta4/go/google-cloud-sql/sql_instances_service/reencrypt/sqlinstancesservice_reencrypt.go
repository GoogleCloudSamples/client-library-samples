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

// [START sqladmin_v1beta4_sqlinstancesservice_reencrypt]

import (
	"context"
	"fmt"
	"io"

	sql "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// reencrypt initiates re-encryption of a CMEK-encrypted Cloud SQL instance with the latest KMS key version.
func reencrypt(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Re-encrypt the instance and optionally re-encrypt automated backups.
	backupType := sqlpb.BackupReencryptionConfig_AUTOMATED
	body := &sqlpb.InstancesReencryptRequest{
		BackupReencryptionConfig: &sqlpb.BackupReencryptionConfig{
			BackupType: &backupType,
		},
	}

	client, err := sql.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sql.NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesReencryptRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Reencrypt(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Reencrypt: %w", err)
	}

	fmt.Fprintf(w, "Re-encryption operation started: %s\n", op.GetName())

	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_reencrypt]
