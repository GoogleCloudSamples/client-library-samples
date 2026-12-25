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

// [START sqladmin_v1beta4_sqlinstancesservice_rotate_entra_id_certificate]

import (
	"context"
	"fmt"
	"io"
	"time"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// rotateEntraIdCertificate rotates the Microsoft Entra ID certificate for a Cloud SQL instance.
func rotateEntraIdCertificate(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Omitting next_version rotates to the most recently added certificate version.
	body := &sqlpb.InstancesRotateEntraIdCertificateRequest{
		RotateEntraIdCertificateContext: &sqlpb.RotateEntraIdCertificateContext{},
	}

	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesRotateEntraIdCertificateRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	op, err := client.RotateEntraIdCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("RotateEntraIdCertificate failed: %w", err)
	}

	opsClient, err := sqladmin.NewSqlOperationsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlOperationsRESTClient failed: %w", err)
	}
	defer opsClient.Close()

	// Cloud SQL operations are asynchronous; poll until complete.
	for op.Status != sqlpb.Operation_DONE {
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}

		op, err = opsClient.Get(ctx, &sqlpb.SqlOperationsGetRequest{
			Project:   projectID,
			Operation: op.Name,
		})
		if err != nil {
			return fmt.Errorf("opsClient.Get failed: %w", err)
		}
	}

	if op.Error != nil && len(op.Error.Errors) > 0 {
		return fmt.Errorf("operation failed: %s", op.Error.Errors[0].Message)
	}

	fmt.Fprintf(w, "Rotated Entra ID certificate for instance: %s\n", instanceID)
	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_rotate_entra_id_certificate]
