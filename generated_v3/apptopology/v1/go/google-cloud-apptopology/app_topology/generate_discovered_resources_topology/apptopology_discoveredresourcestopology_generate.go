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

// [START apptopology_v1_apptopology_generate_discovered_resources_topology]

import (
	"context"
	"fmt"
	"io"

	apptopology "cloud.google.com/go/apptopology/apiv1"
	"cloud.google.com/go/apptopology/apiv1/apptopologypb"
)

// generateDiscoveredResourcesTopology generates discovered resources topology for a domain.
func generateDiscoveredResourcesTopology(ctx context.Context, w io.Writer, projectID string, locationID string, domainID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/discoveredResourcesTopology", projectID, locationID)
	topologyDomains := fmt.Sprintf("projects/%s/locations/%s/domains/%s", projectID, locationID, domainID)

	client, err := apptopology.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("apptopology.NewClient: %w", err)
	}
	defer client.Close()

	schemaName := fmt.Sprintf("projects/%s/locations/%s/domains/%s/schema", projectID, locationID, domainID)
	schema, err := client.GetSchema(ctx, &apptopologypb.GetSchemaRequest{Name: schemaName})
	if err != nil {
		return fmt.Errorf("client.GetSchema: %w", err)
	}

	labelExpr := ""
	for _, nt := range schema.GetNodeTypes() {
		if len(nt.GetLabels()) > 0 {
			labelExpr = nt.GetLabels()[0]
			break
		}
	}
	if labelExpr == "" && len(schema.GetLabelProperties()) > 0 {
		labelExpr = schema.GetLabelProperties()[0].GetLabel()
	}
	if labelExpr == "" {
		return fmt.Errorf("no node labels found in schema %s", schemaName)
	}

	req := &apptopologypb.GenerateDiscoveredResourcesTopologyRequest{
		Name:            name,
		TopologyDomains: []string{topologyDomains},
		Query: &apptopologypb.GenerateDiscoveredResourcesTopologyRequest_Filter{
			Filter: &apptopologypb.GraphPattern{
				StartingNode: &apptopologypb.NodePattern{
					LabelPropertiesPattern: &apptopologypb.LabelPropertiesPattern{
						LabelMatcherExpr: labelExpr,
					},
				},
			},
		},
	}

	resp, err := client.GenerateDiscoveredResourcesTopology(ctx, req)
	if err != nil {
		return fmt.Errorf("client.GenerateDiscoveredResourcesTopology: %w", err)
	}

	graph := resp.GetGraph()
	fmt.Fprintf(w, "Edges: %d\n", len(graph.GetEdges()))
	fmt.Fprintf(w, "Nodes: %d\n", len(graph.GetNodes()))
	return nil
}

// [END apptopology_v1_apptopology_generate_discovered_resources_topology]
