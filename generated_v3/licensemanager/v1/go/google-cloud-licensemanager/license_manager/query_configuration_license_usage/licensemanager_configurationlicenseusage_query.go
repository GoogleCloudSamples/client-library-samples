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

// [START licensemanager_v1_licensemanager_query_configuration_license_usage]

import (
	"context"
	"fmt"
	"io"
	"time"

	licensemanager "cloud.google.com/go/licensemanager/apiv1"
	"cloud.google.com/go/licensemanager/apiv1/licensemanagerpb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// queryConfigurationLicenseUsage queries license usage for a specific configuration.
func queryConfigurationLicenseUsage(ctx context.Context, w io.Writer, projectID string, locationID string, configurationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/configurations/%s", projectID, locationID, configurationID)

	now := time.Now()
	endTime := timestamppb.New(now)
	startTime := timestamppb.New(time.Date(now.Year(), now.Month(), 1, 0, 0, 0, 0, time.UTC))

	client, err := licensemanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating license manager client: %w", err)
	}
	defer client.Close()

	req := &licensemanagerpb.QueryConfigurationLicenseUsageRequest{
		Name:      name,
		StartTime: startTime,
		EndTime:   endTime,
	}

	resp, err := client.QueryConfigurationLicenseUsage(ctx, req)
	if err != nil {
		return fmt.Errorf("querying configuration license usage for %q in location %q in project %q: %w", configurationID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "License usage query successful for configuration %s: %v\n", name, resp)

	return nil
}

// [END licensemanager_v1_licensemanager_query_configuration_license_usage]