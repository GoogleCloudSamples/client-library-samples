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

// [START monitoring_v2_metricservice_monitoredresourcedescriptors_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	monitoring "cloud.google.com/go/monitoring/apiv3/v2"
	"cloud.google.com/go/monitoring/apiv3/v2/monitoringpb"
	"google.golang.org/api/iterator"
)

// listMonitoredResourceDescriptors lists monitored resource descriptors in the specified project.
func listMonitoredResourceDescriptors(ctx context.Context, w io.Writer, projectID string) error {
	name := fmt.Sprintf("projects/%s", projectID)

	client, err := monitoring.NewMetricClient(ctx)
	if err != nil {
		return fmt.Errorf("creating metric client: %w", err)
	}
	defer client.Close()

	req := &monitoringpb.ListMonitoredResourceDescriptorsRequest{
		Name: name,
	}

	it := client.ListMonitoredResourceDescriptors(ctx, req)
	for {
		descriptor, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing monitored resource descriptors for project %q: %w", projectID, err)
		}

		fmt.Fprintf(w, "Descriptor: %s (%s)\n", descriptor.GetDisplayName(), descriptor.GetType())
	}

	return nil
}

// [END monitoring_v2_metricservice_monitoredresourcedescriptors_list]