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

// [START sqladmin_v1_sqlsslcertsservice_insert]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// insert creates a new SSL certificate for a Cloud SQL database instance.
func insert(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	// Newly created SSL certificates require an instance restart before taking effect.
	body := &sqlpb.SslCertsInsertRequest{
		CommonName: "example-client-cert",
	}

	client, err := sqladmin.NewSqlSslCertsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlSslCertsRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlSslCertsInsertRequest{
		Project:  projectID,
		Instance: instanceID,
		Body:     body,
	}

	resp, err := client.Insert(ctx, req)
	if err != nil {
		return fmt.Errorf("Insert: %w", err)
	}

	fmt.Fprintf(w, "Created SSL certificate: %s\n", resp.GetClientCert().GetCertInfo().GetCommonName())
	fmt.Fprintf(w, "SHA1 Fingerprint: %s\n", resp.GetClientCert().GetCertInfo().GetSha1Fingerprint())
	fmt.Fprintf(w, "Operation: %s\n", resp.GetOperation().GetName())

	return nil
}

// [END sqladmin_v1_sqlsslcertsservice_insert]