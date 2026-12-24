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

// [START sqladmin_v1_sqlconnectservice_resolve_connect_settings]

import (
	"context"
	"fmt"
	"io"

	sql "cloud.google.com/go/sql/apiv1"
	"cloud.google.com/go/sql/apiv1/sqlpb"
)

// resolveConnectSettings retrieves connection settings and IP addresses for a Cloud SQL instance by its DNS name.
func resolveConnectSettings(ctx context.Context, w io.Writer, location string, dnsName string) error {
	client, err := sql.NewSqlConnectRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("sql.NewSqlConnectRESTClient: %w", err)
	}
	defer client.Close()

	req := &sqlpb.ResolveConnectSettingsRequest{
		DnsName:  dnsName,
		Location: location,
	}

	resp, err := client.ResolveConnectSettings(ctx, req)
	if err != nil {
		return fmt.Errorf("client.ResolveConnectSettings: %w", err)
	}

	fmt.Fprintf(w, "Successfully resolved connect settings for %s\n", dnsName)
	fmt.Fprintf(w, "Region: %s\n", resp.GetRegion())
	for _, ip := range resp.GetIpAddresses() {
		fmt.Fprintf(w, "IP address: %s (%s)\n", ip.GetIpAddress(), ip.GetType())
	}

	return nil
}

// [END sqladmin_v1_sqlconnectservice_resolve_connect_settings]