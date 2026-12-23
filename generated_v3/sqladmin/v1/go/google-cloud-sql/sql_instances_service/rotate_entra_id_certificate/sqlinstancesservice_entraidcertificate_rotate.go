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

// [START sqladmin_v1_sqlinstancesservice_rotate_entra_id_certificate]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// rotateEntraIdCertificate rotates the Microsoft Entra ID certificate for a Cloud SQL instance.
func rotateEntraIdCertificate(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesRotateEntraIdCertificateRequest{
		Project:  projectID,
		Instance: instanceID,
		Body: &sqlpb.InstancesRotateEntraIdCertificateRequest{
			RotateEntraIdCertificateContext: &sqlpb.RotateEntraIdCertificateContext{},
		},
	}

	op, err := client.RotateEntraIdCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("RotateEntraIdCertificate: %w", err)
	}

	fmt.Fprintf(w, "Rotated Entra ID certificate for instance %s. Operation name: %s\n", instanceID, op.GetName())
	return nil
}

// [END sqladmin_v1_sqlinstancesservice_rotate_entra_id_certificate]