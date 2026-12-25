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

// [START sqladmin_v1beta4_sqlsslcertsservice_get]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// get retrieves a specific SSL certificate for a Cloud SQL instance.
func get(ctx context.Context, w io.Writer, projectID string, instanceID string, sha1Fingerprint string) error {
	client, err := sqladmin.NewSqlSslCertsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlSslCertsRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlSslCertsGetRequest{
		Project:         projectID,
		Instance:        instanceID,
		Sha1Fingerprint: sha1Fingerprint,
	}

	cert, err := client.Get(ctx, req)
	if err != nil {
		return fmt.Errorf("client.Get failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved SSL cert: %s (fingerprint: %s)\n", cert.GetCommonName(), cert.GetSha1Fingerprint())
	return nil
}

// [END sqladmin_v1beta4_sqlsslcertsservice_get]