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

// [START sqladmin_v1_sqlinstancesservice_demote_master]

import (
	"context"
	"fmt"
	"io"

	sql "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
	"google.golang.org/protobuf/types/known/wrapperspb"
)

// demoteMaster demotes a Cloud SQL instance to a read replica.
func demoteMaster(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Skip external replication setup when demoting an instance without an external replica configuration.
	body := &sqlpb.InstancesDemoteMasterRequest{
		DemoteMasterContext: &sqlpb.DemoteMasterContext{
			MasterInstanceName:    instanceID + "-primary",
			SkipReplicationSetup:  true,
			VerifyGtidConsistency: wrapperspb.Bool(false),
		},
	}

	client, err := sql.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesDemoteMasterRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.DemoteMaster(ctx, req)
	if err != nil {
		return fmt.Errorf("DemoteMaster failed: %w", err)
	}

	fmt.Fprintf(w, "Demoted instance %s: operation %s\n", instanceID, op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_demote_master]