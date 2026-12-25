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

// [START sqladmin_v1_sqlsslcertsservice_list]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1"
	sqlpb "cloud.google.com/go/sql/apiv1/sqlpb"
)

// list lists all SSL certificates for a Cloud SQL instance.
func list(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlSslCertsRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlSslCertsRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlSslCertsListRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	resp, err := client.List(ctx, req)
	if err != nil {
		return fmt.Errorf("client.List: %w", err)
	}

	for _, cert := range resp.GetItems() {
		fmt.Fprintf(w, "SSL Certificate: %s (SHA1: %s)\n", cert.GetCommonName(), cert.GetSha1Fingerprint())
	}

	return nil
}

// [END sqladmin_v1_sqlsslcertsservice_list]
