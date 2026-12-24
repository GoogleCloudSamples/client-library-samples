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

// [START sqladmin_v1_sqlinstancesservice_reencrypt]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
	"google.golang.org/protobuf/proto"
)

// reencrypt re-encrypts a Cloud SQL instance and its backups with the primary KMS key version.
func reencrypt(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.InstancesReencryptRequest{
		BackupReencryptionConfig: &sqlpb.BackupReencryptionConfig{
			BackupType:  sqlpb.BackupReencryptionConfig_AUTOMATED.Enum(),
			BackupLimit: proto.Int32(10),
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesReencryptRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Reencrypt(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Reencrypt (project=%s, instance=%s): %w", projectID, instanceID, err)
	}

	fmt.Fprintf(w, "Reencryption operation started: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_reencrypt]
