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

// [START sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// preCheckMajorVersionUpgrade runs a major version upgrade pre-check on a Cloud SQL instance.
func preCheckMajorVersionUpgrade(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.InstancesPreCheckMajorVersionUpgradeRequest{
		PreCheckMajorVersionUpgradeContext: &sqlpb.PreCheckMajorVersionUpgradeContext{
			TargetDatabaseVersion: sqlpb.SqlDatabaseVersion_POSTGRES_15,
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesPreCheckMajorVersionUpgradeRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.PreCheckMajorVersionUpgrade(ctx, req)
	if err != nil {
		return fmt.Errorf("PreCheckMajorVersionUpgrade failed: %w", err)
	}

	fmt.Fprintf(w, "Pre-check major version upgrade operation started: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]