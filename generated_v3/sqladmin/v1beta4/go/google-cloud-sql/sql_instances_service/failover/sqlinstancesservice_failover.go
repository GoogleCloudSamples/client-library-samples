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

// [START sqladmin_v1beta4_sqlinstancesservice_failover]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// failover initiates a failover of a high availability Cloud SQL instance.
func failover(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	// Failover requires the current settings version to avoid concurrent updates.
	instance, err := client.Get(ctx, &sqladminpb.SqlInstancesGetRequest{
		Project:  projectID,
		Instance: instanceID,
	})
	if err != nil {
		return fmt.Errorf("client.Get failed: %w", err)
	}

	body := &sqladminpb.InstancesFailoverRequest{
		FailoverContext: &sqladminpb.FailoverContext{
			SettingsVersion: instance.GetSettings().GetSettingsVersion().GetValue(),
		},
	}

	req := &sqladminpb.SqlInstancesFailoverRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.Failover(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Failover failed: %w", err)
	}

	fmt.Fprintf(w, "Failover operation started: %s\n", op.GetName())
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_failover]
