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

// [START sqladmin_v1_sqlinstancesservice_start_replica]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// startReplica starts replication on a Cloud SQL read replica.
func startReplica(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesStartReplicaRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	op, err := client.StartReplica(ctx, req)
	if err != nil {
		return fmt.Errorf("client.StartReplica: %w", err)
	}

	fmt.Fprintf(w, "Started replica for instance %s. Operation: %s\n", instanceID, op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_start_replica]