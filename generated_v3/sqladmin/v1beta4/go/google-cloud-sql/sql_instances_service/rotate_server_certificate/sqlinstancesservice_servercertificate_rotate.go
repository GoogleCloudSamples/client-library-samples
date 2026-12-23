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

// [START sqladmin_v1beta4_sqlinstancesservice_rotate_server_certificate]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// rotateServerCertificate rolls over to the next server certificate for a Cloud SQL instance.
func rotateServerCertificate(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Rotate to the most recently added certificate version by omitting next_version.
	body := &sqladminpb.InstancesRotateServerCertificateRequest{
		RotateServerCertificateContext: &sqladminpb.RotateServerCertificateContext{},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.SqlInstancesRotateServerCertificateRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.RotateServerCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("RotateServerCertificate: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient: %w", err)
	}
	defer opsClient.Close()

	// Cloud SQL operations are asynchronous; poll until completion.
	for {
		opStatus, err := opsClient.Get(ctx, &sqladminpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.GetName(),
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get: %w", err)
		}
		if opStatus.GetStatus() == sqladminpb.Operation_DONE {
			if opErr := opStatus.GetError(); opErr != nil {
				return fmt.Errorf("operation failed: %v", opErr)
			}
			break
		}

		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}
	}

	fmt.Fprintf(w, "Rotated server certificate for instance: %s\n", instanceID)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_rotate_server_certificate]
