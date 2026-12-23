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

// [START sqladmin_v1_sqlinstancesservice_import]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// importInstance imports data into a Cloud SQL instance from a Cloud Storage object.
func importInstance(ctx context.Context, w io.Writer, projectID string, instanceID string, gcsURI string) error {
	// Configure the import context with the source Cloud Storage object and target database.
	// The Cloud SQL instance service account requires read access to the Cloud Storage object.
	body := &sqlpb.InstancesImportRequest{
		ImportContext: &sqlpb.ImportContext{
			Uri:      gcsURI,
			Database: "example-database",
			FileType: sqlpb.SqlFileType_SQL,
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesImportRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Import(ctx, req)
	if err != nil {
		return fmt.Errorf("Import (project=%s, instance=%s, uri=%s): %w", projectID, instanceID, gcsURI, err)
	}

	fmt.Fprintf(w, "Operation Name: %s\n", op.GetName())
	fmt.Fprintf(w, "Status: %s\n", op.GetStatus())
	fmt.Fprintf(w, "Target ID: %s\n", op.GetTargetId())

	return nil
}

// [END sqladmin_v1_sqlinstancesservice_import]
