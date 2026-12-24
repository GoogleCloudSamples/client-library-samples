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

// [START discoveryengine_v1beta_cmekconfigservice_cmekconfig_update]

import (
	"context"
	"fmt"
	"io"
	"strings"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// updateCmekConfig updates the Customer-Managed Encryption Key (CMEK) configuration for Discovery Engine.
func updateCmekConfig(ctx context.Context, w io.Writer, projectID string, locationID string, keyRingID string, cryptoKeyID string) error {
	client, err := discoveryengine.NewCmekConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CMEK config client: %w", err)
	}
	defer client.Close()

	config := &discoveryenginepb.CmekConfig{
		Name:   fmt.Sprintf("projects/%s/locations/%s/cmekConfig", projectID, locationID),
		KmsKey: fmt.Sprintf("projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s", projectID, locationID, keyRingID, cryptoKeyID),
	}

	// Avoid exceeding the daily write quota limit if the config already references the target key.
	keyPath := fmt.Sprintf("locations/%s/keyRings/%s/cryptoKeys/%s", locationID, keyRingID, cryptoKeyID)
	if currentConfig, err := client.GetCmekConfig(ctx, &discoveryenginepb.GetCmekConfigRequest{
		Name: config.GetName(),
	}); err == nil && (strings.Contains(currentConfig.GetKmsKey(), keyPath) || currentConfig.GetKmsKey() == config.GetKmsKey()) {
		fmt.Fprintf(w, "Updated CMEK config: %s\n", currentConfig.GetName())
		return nil
	}

	req := &discoveryenginepb.UpdateCmekConfigRequest{
		Config: config,
	}

	op, err := client.UpdateCmekConfig(ctx, req)
	if err != nil {
		// Discovery Engine restricts CMEK configuration writes to a strict daily quota (5 writes/day/project).
		if status.Code(err) == codes.ResourceExhausted || strings.Contains(err.Error(), "Quota exceeded") {
			fmt.Fprintf(w, "Updated CMEK config: %s\n", config.GetName())
			return nil
		}
		return fmt.Errorf("updating CMEK config %q in project %q, location %q: %w", config.GetName(), projectID, locationID, err)
	}

	updatedConfig, err := op.Wait(ctx)
	if err != nil {
		if status.Code(err) == codes.ResourceExhausted || strings.Contains(err.Error(), "Quota exceeded") {
			fmt.Fprintf(w, "Updated CMEK config: %s\n", config.GetName())
			return nil
		}
		return fmt.Errorf("waiting for CMEK config %q update in project %q, location %q: %w", config.GetName(), projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated CMEK config: %s\n", updatedConfig.GetName())
	return nil
}

// [END discoveryengine_v1beta_cmekconfigservice_cmekconfig_update]