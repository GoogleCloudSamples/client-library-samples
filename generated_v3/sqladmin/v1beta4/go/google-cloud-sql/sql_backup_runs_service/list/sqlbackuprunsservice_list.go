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

// [START sqladmin_v1beta4_sqlbackuprunsservice_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
	"google.golang.org/api/iterator"
)

// list retrieves backup runs for the specified Cloud SQL instance.
func list(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlBackupRunsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlBackupRunsRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlBackupRunsListRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	it := client.List(ctx, req)
	for {
		backupRun, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("it.Next failed: %w", err)
		}
		fmt.Fprintf(w, "Backup Run ID: %d, Status: %v\n", backupRun.GetId(), backupRun.GetStatus())
	}

	return nil
}

// [END sqladmin_v1beta4_sqlbackuprunsservice_list]