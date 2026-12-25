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

// [START sqladmin_v1_sqlinstancesservice_clone]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqladminpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// clone clones a Cloud SQL instance.
func clone(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqladminpb.InstancesCloneRequest{
		CloneContext: &sqladminpb.CloneContext{
			DestinationInstanceName: "example-cloned-instance",
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesClient failed: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesCloneRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Clone(ctx, req)
	if err != nil {
		return fmt.Errorf("Clone failed: %w", err)
	}

	fmt.Fprintf(w, "Clone operation started: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_clone]
