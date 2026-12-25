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

// [START sqladmin_v1beta4_sqlinstancesservice_servercas_list]

import (
	"context"
	"fmt"
	"io"

	sqladmin "cloud.google.com/go/sql/apiv1beta4"
	"cloud.google.com/go/sql/apiv1beta4/sqlpb"
)

// listServerCas retrieves and lists the server certificate authorities (CAs) for a Cloud SQL instance.
func listServerCas(ctx context.Context, w io.Writer, projectID string, instanceID string) error {
	client, err := sqladmin.NewSqlInstancesRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSqlInstancesRESTClient failed: %w", err)
	}
	defer client.Close()

	req := &sqlpb.SqlInstancesListServerCasRequest{
		Project:  projectID,
		Instance: instanceID,
	}

	resp, err := client.ListServerCas(ctx, req)
	if err != nil {
		return fmt.Errorf("ListServerCas failed: %w", err)
	}

	fmt.Fprintf(w, "Active version: %s\n", resp.GetActiveVersion())
	for _, cert := range resp.GetCerts() {
		fmt.Fprintf(w, "Common name: %s, SHA1 fingerprint: %s\n", cert.GetCommonName(), cert.GetSha1Fingerprint())
	}

	return nil
}

// [END sqladmin_v1beta4_sqlinstancesservice_servercas_list]