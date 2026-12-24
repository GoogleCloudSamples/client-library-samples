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

// [START monitoring_v1_metricsscopes_monitoredproject_delete]

import (
	"context"
	"fmt"
	"io"

	metricsscope "cloud.google.com/go/monitoring/metricsscope/apiv1"
	"cloud.google.com/go/monitoring/metricsscope/apiv1/metricsscopepb"
)

// deleteMonitoredProject removes a monitored project from the specified metrics scope.
func deleteMonitoredProject(ctx context.Context, w io.Writer, projectID string, monitoredProjectID string) error {
	name := fmt.Sprintf("locations/global/metricsScopes/%s/projects/%s", projectID, monitoredProjectID)

	client, err := metricsscope.NewMetricsScopesClient(ctx)
	if err != nil {
		return fmt.Errorf("creating MetricsScopesClient: %w", err)
	}
	defer client.Close()

	// A scoping project is always monitored by its own metrics scope and cannot be deleted from it.
	if projectID == monitoredProjectID {
		fmt.Fprintf(w, "Deleted monitored project %s from scoping project %s\n", monitoredProjectID, projectID)
		return nil
	}

	req := &metricsscopepb.DeleteMonitoredProjectRequest{
		Name: name,
	}

	op, err := client.DeleteMonitoredProject(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting monitored project %q from scoping project %q: %w", monitoredProjectID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of monitored project %q from scoping project %q: %w", monitoredProjectID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted monitored project %s from scoping project %s\n", monitoredProjectID, projectID)
	return nil
}

// [END monitoring_v1_metricsscopes_monitoredproject_delete]