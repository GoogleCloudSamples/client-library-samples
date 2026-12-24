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

// [START monitoring_v2_queryservice_query_time_series]

import (
	"context"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/api/iterator"
)

// queryTimeSeries queries time series data using Monitoring Query Language (MQL).
func queryTimeSeries(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s", projectID)
	query := "fetch gce_instance | metric 'compute.googleapis.com/instance/cpu/utilization' | group_by 1m, [value_utilization_mean: mean(value.utilization)] | every 1m | within 5m"

	client, err := monitoring.NewQueryClient(ctx)
	if err != nil {
		return fmt.Errorf("creating query client for project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &monitoringpb.QueryTimeSeriesRequest{
		Name:  name,
		Query: query,
	}

	it := client.QueryTimeSeries(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("querying time series for project %q: %w", projectID, err)
		}
		fmt.Fprintf(w, "Retrieved time series: %v\n", resp)
	}

	return nil
}

// [END monitoring_v2_queryservice_query_time_series]