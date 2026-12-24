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

// [START sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
	"google.golang.org/protobuf/proto"
	"google.golang.org/protobuf/types/known/durationpb"
)

// acquireSsrsLease acquires an SSRS lease on a Cloud SQL instance.
func acquireSsrsLease(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	body := &sqlpb.InstancesAcquireSsrsLeaseRequest{
		AcquireSsrsLeaseContext: &sqlpb.AcquireSsrsLeaseContext{
			SetupLogin:     proto.String("ssrs_setup_user"),
			ServiceLogin:   proto.String("ssrs_service_user"),
			ReportDatabase: proto.String("ReportServer"),
			Duration: &durationpb.Duration{
				Seconds: 3600,
			},
		},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesAcquireSsrsLeaseRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	resp, err := client.AcquireSsrsLease(ctx, req)
	if err != nil {
		return fmt.Errorf("AcquireSsrsLease failed: %w", err)
	}

	fmt.Fprintf(w, "Acquired SSRS lease with operation ID: %s\n", resp.GetOperationId())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]