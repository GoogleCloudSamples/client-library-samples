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

// [START retail_v2alpha_projectservice_loggingconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateLoggingConfig updates the logging configuration for a project in Retail API.
func updateLoggingConfig(ctx context.Context, w io.Writer, projectID string) error {
	loggingConfig := &retailpb.LoggingConfig{
		Name: fmt.Sprintf("projects/%s/loggingConfig", projectID),
		DefaultLogGenerationRule: &retailpb.LoggingConfig_LogGenerationRule{
			LoggingLevel: retailpb.LoggingConfig_LOG_WARNINGS_AND_ABOVE,
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"default_log_generation_rule"},
	}

	client, err := retail.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ProjectClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateLoggingConfigRequest{
		LoggingConfig: loggingConfig,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateLoggingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating logging config in project %q: %w", projectID, err)
	}

	fmt.Fprintf(w, "Updated logging config: %s\n", resp.GetName())

	return nil
}

// [END retail_v2alpha_projectservice_loggingconfig_update]