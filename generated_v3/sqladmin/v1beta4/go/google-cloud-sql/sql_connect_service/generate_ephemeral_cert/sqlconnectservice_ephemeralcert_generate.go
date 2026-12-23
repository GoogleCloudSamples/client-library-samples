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

// [START sqladmin_v1beta4_sqlconnectservice_generate_ephemeral_cert]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	sqladminpb "cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// generateEphemeralCert generates an ephemeral SSL certificate for connecting to a Cloud SQL instance.
func generateEphemeralCert(ctx context.Context, w io.Writer, projectID string, instanceID string, publicKey string) error {
	client, err := sqladmin.NewSqlConnectRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sqladmin.NewSqlConnectRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqladminpb.GenerateEphemeralCertRequest{
		Project:   projectID,
		Instance:  instanceID,
		PublicKey: publicKey,
	}

	resp, err := client.GenerateEphemeralCert(ctx, req)
	if err != nil {
		return fmt.Errorf("GenerateEphemeralCert: %w", err)
	}

	fmt.Fprintf(w, "Generated ephemeral certificate for instance %s:\n%s\n", instanceID, resp.GetEphemeralCert().GetCert())

	return nil
}

// [END sqladmin_v1beta4_sqlconnectservice_generate_ephemeral_cert]
