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

// [START dialogflow_v3beta1_securitysettingsservice_securitysettings_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listSecuritySettings lists the security settings in the specified project and location.
func listSecuritySettings(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewSecuritySettingsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating SecuritySettingsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.ListSecuritySettingsRequest{
		Parent: parent,
	}

	it := client.ListSecuritySettings(ctx, req)
	for {
		setting, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing security settings for project %q in location %q: %w", projectID, locationID, err)
		}

		fmt.Fprintf(w, "Security setting: %s (%s)\n", setting.GetName(), setting.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3beta1_securitysettingsservice_securitysettings_list]